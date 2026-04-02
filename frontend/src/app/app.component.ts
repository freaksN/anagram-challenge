import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import { AnagramCheckComponent, AnagramFacadeService, AnagramMatchesComponent } from './anagram';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [AnagramCheckComponent, AnagramMatchesComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})

export class AppComponent {
  private readonly anagramFacadeService = inject(AnagramFacadeService);
  readonly errorMessage = this.anagramFacadeService.errorMessage;
}
